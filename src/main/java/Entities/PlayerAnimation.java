package Entities;

public enum PlayerAnimation {
    BOW_REST("Bow_Rest"),
    HANDBOW_REST("Handbow_Rest"),
    SIEGEBOW_REST("Siegebow_Rest"),
    HAND_CROSSBOW_IDLE("Ranged_1H_Aiming"),
    HAND_CROSSBOW_SHOOT("Ranged_1H_Shoot"),
    HAND_CROSSBOW_RELOAD("Ranged_1H_Reload"),
    BOW_FORWARD("Bow_Forward"),
    BOW_BACKWARD("Bow_Backward"),
    BOW_LEFT("Bow_Left"),
    BOW_RIGHT("Bow_Right"),
    HANDBOW_FORWARD("Handbow_Forward"),
    HANDBOW_BACKWARD("Handbow_Backward"),
    HANDBOW_LEFT("Handbow_Left"),
    HANDBOW_RIGHT("Handbow_Right"),
    SIEGEBOW_FORWARD("Siegebow_Forward"),
    SIEGEBOW_BACKWARD("Siegebow_Backward"),
    SIEGEBOW_LEFT("Siegebow_Left"),
    SIEGEBOW_RIGHT("Siegebow_Right"),
    CROSSBOW_IDLE("Ranged_2H_Aiming"),
    CROSSBOW_SHOOT("Ranged_2H_Shoot"),
    CROSSBOW_RELOAD("Ranged_2H_Reload"),
    DEATH("Death_A"),
    GROUND_REST("Lie_Idle"),
    CHEER("Cheering"),
    BOW_DRAW("Ranged_Bow_Draw"),
    BOW_IDLE("Ranged_Bow_Idle"),
    BOW_RELEASE("Ranged_Bow_Release"),
    MAGIC_CAST("Ranged_Magic_Spellcasting"),
    MAGIC_RAISE("Ranged_Magic_Raise"),
    MAGIC_SHOOT("Ranged_Magic_Shoot"),
    TWO_HANDED_SLICE("Melee_2H_Attack_Slice"),
    TWO_HANDED_CHOP("Melee_2H_Attack_Chop"),
    TWO_HANDED_FINISHER("Melee_2H_Attack_Spinning"),
    TWO_HANDED_STAB("Melee_2H_Attack_Stab"),
    // Movement
    WALK("Walking_A.001"),
    WALK_BACKWARD("Walking_Backwards"),
    RUN("Running_A"),
    BOW_RUN("Running_HoldingBow"),
    RUN_STRAFE_LEFT("Running_Strafe_Left"),
    RUN_STRAFE_RIGHT("Running_Strafe_Right"),
    SNEAK("Sneaking"),
    CRAWL("Crawling"),
    CROUCH("Crouching"),

    // Jump
    JUMP("Jump_Full_Short"),
    JUMP_LONG("Jump_Full_Long"),
    JUMP_START("Jump_Start"),
    JUMP_IDLE("Jump_Idle"),
    JUMP_LAND("Jump_Land"),

    // Dodge
    DODGE_FORWARD("Dodge_Forward"),
    DODGE_BACKWARD("Dodge_Backward"),
    DODGE_LEFT("Dodge_Left"),
    DODGE_RIGHT("Dodge_Right"),
    // One-handed combat

    ATTACK_CHOP("Melee_1H_Attack_Chop"),
    ATTACK_JUMP_CHOP("Melee_1H_Attack_Jump_Chop"),
    ATTACK_DIAGONAL("Melee_1H_Attack_Slice_Diagonal"),
    ATTACK_HORIZONTAL("Melee_1H_Attack_Slice_Horizontal"),
    ATTACK_STAB("Melee_1H_Attack_Stab"),

    // Blocking
    BLOCK_IDLE("Melee_Block"),
    BLOCK("Melee_Blocking"),
    BLOCK_ATTACK("Melee_Block_Attack"),
    BLOCK_HIT("Melee_Block_Hit"),

    // Idle
    MELEE_IDLE("Melee_2H_Idle"),
    UNARMED_IDLE("Melee_Unarmed_Idle");
    private final String animationName;

    PlayerAnimation(String animationName) {
        this.animationName = animationName;
    }

    public String getAnimationName() {
        return animationName;
    }
}
