package com.randomvisls.emotes;

public class EmoteManager {
    public enum EmoteType {
        NONE("Нет"),
        WAVE("Поднять руку"),
        SMILE("Улыбка"),
        DANCE("Танец"),
        DAB("Дэб"),
        SALUTE("Салют");

        public final String displayName;

        EmoteType(String displayName) {
            this.displayName = displayName;
        }
    }

    private static EmoteType currentEmote = EmoteType.NONE;
    private static int ticksRemaining = 0;

    public static void playEmote(EmoteType type, int durationTicks) {
        if (type == null || type == EmoteType.NONE || durationTicks <= 0) {
            stopEmote();
            return;
        }
        currentEmote = type;
        ticksRemaining = durationTicks;
    }

    public static void stopEmote() {
        currentEmote = EmoteType.NONE;
        ticksRemaining = 0;
    }

    public static void tick() {
        if (ticksRemaining > 0) {
            ticksRemaining--;
            if (ticksRemaining <= 0) {
                stopEmote();
            }
        }
    }

    public static EmoteType getCurrentEmote() {
        return currentEmote;
    }

    public static boolean isPlaying() {
        return currentEmote != EmoteType.NONE && ticksRemaining > 0;
    }
}
