"""Build original Dawn weapons. Class-fitted armor is built by fit_armor.py."""

from pathlib import Path
import math

out = Path(__file__).resolve().parents[1] / "resources/outpost/equipment"
out.mkdir(parents=True, exist_ok=True)


class Mesh:
    def __init__(self, tier):
        self.lines = [f"mtllib tier-{tier}.mtl", "vt 0.5 0.5"]
        self.v = 0
        self.n = 0

    def face(self, points, material):
        self.lines += ["usemtl " + material]
        a, b, c = points[:3]
        u = [b[i] - a[i] for i in range(3)]
        v = [c[i] - a[i] for i in range(3)]
        n = [
            u[1] * v[2] - u[2] * v[1],
            u[2] * v[0] - u[0] * v[2],
            u[0] * v[1] - u[1] * v[0],
        ]
        length = math.sqrt(sum(x * x for x in n)) or 1
        self.lines += ["v " + " ".join(map(str, p)) for p in points] + [
            "vn " + " ".join(str(x / length) for x in n)
        ]
        self.n += 1
        for i in range(1, len(points) - 1):
            self.lines.append(
                "f " + " ".join(f"{self.v+j+1}/1/{self.n}" for j in [0, i, i + 1])
            )
        self.v += len(points)

    def box(self, x, y, z, w, h, d, mat="metal"):
        points = [
            (x + a * w / 2, y + b * h / 2, z + c * d / 2)
            for a, b, c in [
                (-1, -1, -1),
                (1, -1, -1),
                (1, -1, 1),
                (-1, -1, 1),
                (-1, 1, -1),
                (1, 1, -1),
                (1, 1, 1),
                (-1, 1, 1),
            ]
        ]
        for face in [
            (0, 1, 2, 3),
            (4, 7, 6, 5),
            (3, 2, 6, 7),
            (0, 4, 5, 1),
            (1, 5, 6, 2),
            (0, 3, 7, 4),
        ]:
            self.face([points[i] for i in face], mat)

    def peak(self, x, y, z, w, h, mat="trim"):
        p = [
            (x - w / 2, y, z - w / 2),
            (x + w / 2, y, z - w / 2),
            (x + w / 2, y, z + w / 2),
            (x - w / 2, y, z + w / 2),
            (x, y + h, z),
        ]
        for f in [(0, 1, 4), (1, 2, 4), (2, 3, 4), (3, 0, 4)]:
            self.face([p[i] for i in f], mat)

    def save(self, name):
        (out / (name + ".obj")).write_text("\n".join(self.lines) + "\n")


(out / "tier-3.mtl").write_text(
    "newmtl metal\nKd 0.58 0.65 0.73\nnewmtl trim\nKd 0.95 0.66 0.21\nnewmtl gem\nKd 0.15 0.95 0.8\n"
)
m = Mesh(3)
m.box(0, 0.95, 0, 0.24, 1.6, 0.12)
m.peak(0, 1.75, 0, 0.36, 0.46, "metal")
m.box(0, 0.10, 0, 0.82, 0.13, 0.2, "trim")
m.box(0, -0.2, 0, 0.12, 0.5, 0.13)
m.box(0, -0.48, 0, 0.2, 0.14, 0.2, "trim")
m.box(0, 0.38, 0.085, 0.13, 0.2, 0.06, "gem")
m.save("dawnblade")
m = Mesh(3)
m.box(0, 0.70, 0, 0.09, 2.0, 0.09)
m.box(0, 1.60, 0, 0.48, 0.1, 0.18, "trim")
m.peak(0, 1.66, 0, 0.40, 0.52, "gem")
m.peak(-0.27, 1.40, 0, 0.14, 0.60)
m.peak(0.27, 1.40, 0, 0.14, 0.60)
m.save("dawnstaff")

# Crossbow rails follow +Z. Limb tips sweep back toward the latch at the grip.
(out / "crossbows.mtl").write_text(
    "newmtl walnut\nKd 0.44 0.24 0.12\nnewmtl steel\nKd 0.40 0.48 0.55\n"
    "newmtl brass\nKd 0.88 0.60 0.25\nnewmtl cord\nKd 0.78 0.73 0.62\n"
)


def spar(mesh, start, end, width, height, material):
    dx, dz = end[0] - start[0], end[2] - start[2]
    length = math.hypot(dx, dz)
    nx, nz = -dz / length * width / 2, dx / length * width / 2
    rings = [
        [
            (cx + side * nx, cy + up * height / 2, cz + side * nz)
            for side, up in [(1, -1), (1, 1), (-1, 1), (-1, -1)]
        ]
        for cx, cy, cz in [start, end]
    ]
    for i in range(4):
        j = (i + 1) % 4
        mesh.face([rings[0][i], rings[1][i], rings[1][j], rings[0][j]], material)
    mesh.face(rings[0], material)
    mesh.face(rings[1][::-1], material)


for siege in [False, True]:
    m = Mesh(3)
    m.lines[0] = "mtllib crossbows.mtl"
    nose = 0.95 if siege else 0.52
    span = 0.90 if siege else 0.60
    m.box(0, 0.04, nose / 2 - 0.08, 0.17, 0.13, nose + 0.16, "walnut")
    m.box(0, -0.07, 0, 0.13, 0.31, 0.16, "walnut")
    m.box(0, 0.13, nose / 2, 0.065, 0.05, nose, "steel")
    if siege:
        spar(m, (0, 0.02, -0.07), (0, -0.10, -0.55), 0.23, 0.19, "walnut")
    for side in [-1, 1]:
        for y in [0.02, 0.17] if siege else [0.10]:
            elbow = (side * span * 0.55, y, nose - 0.10)
            tip = (side * span, y, nose * 0.49)
            spar(m, (0, y, nose), elbow, 0.12, 0.08, "brass" if siege else "steel")
            spar(m, elbow, tip, 0.075, 0.055, "steel")
            spar(m, tip, (0, y, 0.04), 0.018, 0.018, "cord")
    m.save("siege-crossbow" if siege else "hand-crossbow")
