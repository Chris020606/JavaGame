import java.util.Random;
import java.util.function.BiPredicate;

/** Small home-centred daily routine: visit neighbours, pause, then return home. */
public final class CitizenRoutine {
    public float x, z, yaw;
    public boolean walking;
    private float homeX, homeZ;
    private boolean placed;
    private final Random random;
    private int visitsUntilHome;
    private boolean needsDestination = true;
    private float tx, tz;
    private final float pace;
    private float speed;
    public float strideFrame;
    private boolean attentive;

    /** Separate approach and departure distances prevent flicker at conversation range. */
    public boolean attend(float distance, boolean speaking) {
        attentive = speaking || distance < (attentive ? 3.5f : 2.7f);
        return attentive;
    }

    private float wait;

    public CitizenRoutine(CitadelNpc npc) {
        this(npc, new Random());
    }

    CitizenRoutine(CitadelNpc npc, Random random) {
        this.random = random;
        x = homeX = npc.x();
        z = homeZ = npc.z();
        yaw = npc.yaw();
        pace = random.nextFloat(.72f, 1.05f);
        wait = random.nextFloat(.3f, 7f);
        visitsUntilHome = random.nextInt(2, 5);
    }

    public void update(float dt, boolean talking, BiPredicate<Float, Float> walkable) {
        walking = false;
        if (!Float.isFinite(dt) || dt <= 0) return;
        // Old home positions can overlap scenery. Recover into the nearest clear courtyard.
        if (!placed && !walkable.test(x, z)) {
            boolean found = false;
            for (float radius = .5f; radius <= 8 && !found; radius += .5f) {
                for (int i = 0; i < 16; i++) {
                    double angle = i * Math.PI / 8;
                    float nx = x + (float) Math.cos(angle) * radius,
                            nz = z + (float) Math.sin(angle) * radius;
                    if (walkable.test(nx, nz)) {
                        homeX = x = nx;
                        homeZ = z = nz;
                        found = true;
                        break;
                    }
                }
            }
            if (!found) return;
        }
        placed = true;
        if (talking) {
            speed = 0;
            wait = Math.max(wait, .65f);
            return;
        }
        dt = Math.min(dt, .05f);
        if (wait > 0) {
            wait -= dt;
            return;
        }
        if (needsDestination && !chooseDestination(walkable)) {
            wait = random.nextFloat(.4f, 1.2f);
            return;
        }
        float dx = tx - x, dz = tz - z, distance = (float) Math.hypot(dx, dz);
        if (distance < .1f) {
            pause();
            return;
        }
        // Ease into the stride and shorten the last steps before each stop.
        speed = Math.min(speed + dt * 1.8f, Math.min(pace, (float) Math.sqrt(2.6f * distance)));
        float step = Math.min(distance, dt * speed);
        float nx = x + dx / distance * step, nz = z + dz / distance * step;
        if (!walkable.test(nx, nz)) {
            pause();
            return;
        }
        x = nx;
        z = nz;
        yaw = (float) Math.toDegrees(Math.atan2(dx, dz));
        strideFrame += step * 32f;
        walking = true;
    }

    private boolean chooseDestination(BiPredicate<Float, Float> walkable) {
        for (int attempt = 0; attempt < 12; attempt++) {
            boolean returning = visitsUntilHome <= 0 && attempt == 0;
            double angle = random.nextDouble(Math.PI * 2);
            float radius = returning ? 0 : random.nextFloat(1.4f, 3.8f);
            tx = homeX + radius * (float) Math.cos(angle);
            tz = homeZ + radius * (float) Math.sin(angle);
            float dx = tx - x, dz = tz - z;
            int steps = (int) Math.ceil(Math.hypot(dx, dz) / .25);
            if (steps < 4) continue;
            int i = 1;
            while (i <= steps && walkable.test(x + dx * i / steps, z + dz * i / steps)) i++;
            if (i <= steps) continue;
            needsDestination = false;
            visitsUntilHome = returning ? random.nextInt(2, 5) : visitsUntilHome - 1;
            return true;
        }
        return false;
    }

    private void pause() {
        speed = 0;
        needsDestination = true;
        wait = random.nextFloat(1.2f, 6f);
    }
}
