package net.exylia.exyliaKillCam.config;

import net.exylia.lib.config.Comment;
import net.exylia.lib.config.ConfigFile;
import net.exylia.lib.config.Languages;
import net.exylia.lib.config.Menu;
import net.exylia.lib.config.Time;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Settings stored in {@code config.yml}.
 */
public record KillCamSettings(
        @Comment("Language of this plugin's messages and hotbar. 'default' follows the language set in")
        @Comment("ExyliaLib's config.yml; de, en, es, fr, it, nb, pl, pt, ru or tr set this plugin alone. Each one is a folder under")
        @Comment("lang/ you can edit.")
        String language,

        @Comment("")
        @Comment("What a killcam shows and for how long.")
        Killcam killcam,

        @Comment("")
        @Comment("Which deaths get a killcam.")
        Deaths deaths,

        @Comment("")
        @Comment("The recording every killcam is cut from: the last seconds around every player, kept in memory.")
        Recording recording,

        @Comment("")
        @Comment("ExyliaKillEffect, when it is installed.")
        KillEffects killEffects,

        @Comment("")
        @Comment("How a killcam is filmed. With ExyliaKillEffect installed, the killcam style the killer has")
        @Comment("equipped overrides any of these values; without it, every killcam is filmed this way.")
        Style style) {

    public KillCamSettings() {
        this(Languages.DEFAULT, new Killcam(), new Deaths(), new Recording(), new KillEffects(), new Style());
    }

    /** The last shot of a killcam, around the body. */
    public enum Finale {
        /** Circles the body. */
        ORBIT,
        /** Pulls up and away from it. */
        RISE,
        /** Stays where the killing blow was seen from. */
        HOLD
    }

    /** What a player gets after dying, until they pick otherwise with /killcam mode. */
    public enum Mode {
        /** The killcam starts by itself after the respawn. */
        AUTO,
        /** A clickable line in chat offers it. */
        ASK,
        /** Nothing; /killcam still shows the last death. */
        OFF
    }

    /** The {@code killcam} section. */
    public record Killcam(
            @Comment("What players get until they choose with /killcam mode: AUTO, ASK or OFF.")
            Mode defaultMode,

            @Comment("How much of the fight is shown before the death.")
            @Time(Time.Unit.SECONDS) @Menu.Range(min = 1, max = 60) int secondsBefore,

            @Comment("How long the last moment before the death plays in slow motion, in seconds. 0 = never.")
            @Menu.Range(min = 0, max = 10, step = 0.5) double slowMotionSeconds,

            @Comment("How fast that slow motion plays: 0.5 is half speed.")
            @Menu.Range(min = 0.1, max = 1, step = 0.05) double slowMotionSpeed,

            @Comment("Whether the killcam is watched through the killer's eyes. false = from behind the victim.")
            boolean firstPerson,

            @Comment("How long the camera stays on the body after the death, for the fall and the kill effect.")
            @Time(Time.Unit.SECONDS) @Menu.Range(min = 0, max = 30) int holdSeconds,

            @Comment("Whether players respawn by themselves, so the killcam follows the death without a click.")
            @Comment("Only for players whose mode is AUTO.")
            boolean autoRespawn,

            @Comment("How long /killcam can still show a player's last death.")
            @Comment("exyliakillcam.rewatch.<n> gives a rank <n> minutes instead; the highest wins.")
            @Time(Time.Unit.MINUTES) @Menu.Range(min = 0, max = 1440) int rewatchMinutes,

            @Comment("Whether each hit the victim took is written in their chat as the killcam passes it:")
            @Comment("who, how much and which hit it was. Never reach or aim numbers.")
            boolean narrateHits) {

        public Killcam() {
            this(Mode.AUTO, 6, 1.0, 0.35, true, 3, true, 5, true);
        }
    }

    /** The {@code deaths} section. */
    public record Deaths(
            @Comment("Whether a death to a mob gets a killcam too, not only a death to a player.")
            boolean mobs,

            @Comment("Worlds where nobody gets a killcam.")
            List<String> disabledWorlds,

            @Comment("Whether a death another plugin is in charge of (a duel, an event, a match, an FFA arena,")
            @Comment("anything that holds the player or takes over what they drop) waits until that plugin lets")
            @Comment("the player go, and plays then. Keep it on.")
            boolean skipHeldPlayers) {

        public Deaths() {
            this(false, List.of(), true);
        }
    }

    /** The {@code recording} section. */
    public record Recording(
            @Comment("How far around the victim the killcam shows what happened, in blocks (8-96).")
            @Menu.Range(min = 8, max = 96, step = 4) double radius,

            @Comment("Whether players in vanish are kept out of every killcam.")
            boolean hideVanished) {

        public Recording() {
            this(24, true);
        }
    }

    /** The {@code kill-effects} section. */
    public record KillEffects(
            @Comment("Whether the killer's kill effect plays again, for the viewer alone, when the body falls.")
            @Comment("Needs ExyliaKillEffect 1.9.0 or newer; older versions are skipped without a word.")
            boolean replay) {

        public KillEffects() {
            this(true);
        }
    }

    /** The {@code style} section. */
    public record Style(
            @Comment("Palette colour the view is tinted with while the last moment slows down, written without")
            @Comment("braces (primary, error, info...), and how strong it is, 0 to 1. 0 = no tint.")
            String tint,
            @Menu.Range(min = 0, max = 1, step = 0.05) double tintOpacity,

            @Comment("Palette colour the view flashes as the frozen blow ends, and how strong. 0 = no flash.")
            String flash,
            @Menu.Range(min = 0, max = 1, step = 0.05) double flashOpacity,

            @Comment("Whether the killing blow freezes on black with only the killer and the victim outlined.")
            boolean impactFrame,

            @Comment("How long the killing blow stays frozen, in milliseconds. 0 = no freeze.")
            @Menu.Range(min = 0, max = 2000, step = 50) int impactMillis,

            @Comment("How hard the camera shakes while the blow is frozen, in blocks. 0 = still.")
            @Menu.Range(min = 0, max = 0.5, step = 0.01) double shake,

            @Comment("Whether a kill by arrow, trident or any other projectile follows it in flight.")
            boolean projectileCam,

            @Comment("The last shot, around the body: ORBIT circles it, RISE pulls up and away, HOLD stays still.")
            Finale finale,

            @Comment("Whether black bars frame the view from the slow motion on.")
            boolean letterbox,

            @Comment("How fast the line with the killer and the weapon is written, in characters a second.")
            @Comment("0 = all at once.")
            @Menu.Range(min = 0, max = 200) int typewriter,

            @Comment("The sounds of the killing blow and of the title landing over it, as name|volume|pitch.")
            @Comment("Played to the viewer alone. Empty = silent.")
            String impactSound,
            String titleSound) {

        public Style() {
            this("primary", 0.18, "letters", 0.8, true, 400, 0.12, true, Finale.ORBIT, true, 40,
                    "block.note_block.basedrum|0.8|0.6", "block.note_block.bell|0.5|1.2");
        }

        /**
         * This style with another's values over it: the killer's equipped style,
         * keyed as in this section ({@code tint-opacity}, {@code impact-frame}).
         * Unknown keys and values of the wrong kind keep this style's.
         */
        public @NotNull Style over(@NotNull Map<String, ?> values) {
            if (values.isEmpty()) return this;
            return new Style(text(values, "tint", tint), number(values, "tint-opacity", tintOpacity),
                    text(values, "flash", flash), number(values, "flash-opacity", flashOpacity),
                    flag(values, "impact-frame", impactFrame), (int) number(values, "impact-millis", impactMillis),
                    number(values, "shake", shake), flag(values, "projectile-cam", projectileCam),
                    finale(values.get("finale"), finale), flag(values, "letterbox", letterbox),
                    (int) number(values, "typewriter", typewriter),
                    text(values, "impact-sound", impactSound), text(values, "title-sound", titleSound));
        }

        private static String text(Map<String, ?> values, String key, String fallback) {
            Object value = values.get(key);
            return value == null ? fallback : String.valueOf(value);
        }

        private static double number(Map<String, ?> values, String key, double fallback) {
            Object value = values.get(key);
            if (value instanceof Number number) return number.doubleValue();
            if (value instanceof String text) {
                try {
                    return Double.parseDouble(text.trim());
                } catch (NumberFormatException wrong) {
                    return fallback;
                }
            }
            return fallback;
        }

        private static boolean flag(Map<String, ?> values, String key, boolean fallback) {
            Object value = values.get(key);
            if (value instanceof Boolean flag) return flag;
            if ("true".equals(value) || "false".equals(value)) return Boolean.parseBoolean((String) value);
            return fallback;
        }

        private static Finale finale(Object value, Finale fallback) {
            if (value == null) return fallback;
            try {
                return Finale.valueOf(String.valueOf(value).trim().toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException unknown) {
                return fallback;
            }
        }
    }

    private static ConfigFile<KillCamSettings> file;

    /** Keeps the loaded file so {@link #get()} reads the current snapshot. */
    public static void install(ConfigFile<KillCamSettings> loaded) {
        file = loaded;
    }

    /** The loaded file, for the settings screens. */
    public static ConfigFile<KillCamSettings> file() {
        return file;
    }

    /** The current snapshot, or the defaults before the file loaded: never {@code null}. */
    public static KillCamSettings get() {
        return file == null ? new KillCamSettings() : file.get();
    }
}
