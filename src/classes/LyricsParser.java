package us.m0vy.moondlc.m0vyguard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LyricsParser {
    private static final Pattern PATTERN = Pattern.compile("\\[(\\d{2}):(\\d{2})\\.(\\d{2,3})\\]");
    private final String text;
    private final String text2;
    private final String text3;
    private final long id_6359;
    private final List list;
    private final boolean id_8040;
    private static final int id_8041 = 2143956818;
    private static final int id_8042 = 1187715933;

    public LyricsParser(String text, String text2, String text3, long var4, List list, boolean var7) {
        this.text = text;
        this.text2 = text2;
        this.text3 = text3;
        this.id_6359 = var4;
        this.list = list != null ? list : Collections.emptyList();
        this.id_8040 = var7;
    }

    public String getText3() {
        return this.text3;
    }

    public long Cls_778() {
        return this.id_6359;
    }

    public List getList() {
        return this.list;
    }

    public boolean hasLyrics() {
        return this.id_8040 && !this.list.isEmpty();
    }

    public String getText2() {
        return this.text2;
    }

    public String getText() {
        return this.text;
    }

    public static LyricsParser create(String text3, String text2, String text4, long var3, String text5) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
        }

        if (text5 != null && !text5.trim().isEmpty()) {
            ArrayList<TimedLyricText> timedLyricTexts = new ArrayList<>();
            String[] parts = text5.split("\\r?\\n");

            for (String text6 : parts) {
                String text7 = text6.trim();
                if (!text7.isEmpty()) {
                    Matcher matcher = PATTERN.matcher(text7);
                    ArrayList<Long> list = new ArrayList<>();

                    int end;
                    for (end = 0; matcher.find(); end = matcher.end()) {
                        long var16 = Long.parseLong(matcher.group(1));
                        double var18 = Double.parseDouble(matcher.group(2));
                        long var20 = (long)(
                            var16 * 60000L
                                + var18 * 1000.0
                        );
                        list.add((Long)var20);
                    }

                    if (!list.isEmpty()) {
                        String text = text7.substring(end).trim();
                        if (!text.isEmpty()) {
                            for (Long time : list) {
                                timedLyricTexts.add(new TimedLyricText(time, text));
                            }
                        }
                    }
                }
            }

            if (timedLyricTexts.isEmpty()) {
                return create(text3, text2, text4, var3);
            }

            timedLyricTexts.sort(LyricsParser::id_8050);
            ArrayList list = new ArrayList(timedLyricTexts.size());

            for (int i = 0; i < timedLyricTexts.size(); i++) {
                TimedLyricText timedLyricTexts2 = (TimedLyricText)timedLyricTexts.get(i);
                long startTime = timedLyricTexts2.time;
                long var29 = i + 1 < timedLyricTexts.size() ? ((TimedLyricText)timedLyricTexts.get(i + 1)).time : startTime + 4500L;
                long var30 = var29 - startTime;
                long endTime;
                if (var30 > 7000L) {
                    endTime = startTime
                        + Math.min(
                            var30,
                            Math.max(3000L, timedLyricTexts2.text.length() * 110L)
                        );
                } else {
                    endTime = Math.max(startTime + 800L, var29 - 80L);
                }

                List words = id_8060(timedLyricTexts2.text, startTime, endTime);
                list.add(new LyricLine(startTime, endTime, timedLyricTexts2.text, words));
            }

            return new LyricsParser(text3, text2, text4, var3, list, true);
        } else {
            return create(text3, text2, text4, var3);
        }
    }

    public LyricLine findLyricLine(long time) {
        if (this.list.isEmpty()) {
            return null;
        }

        if (time < ((LyricLine)this.list.get(0)).getStartTime()) {
            return (LyricLine)this.list.get(0);
        }

        for (int i = 0; i < this.list.size(); i++) {
            LyricLine list = (LyricLine)this.list.get(i);
            if (time >= list.getStartTime() && time <= list.getEndTime()) {
                return list;
            }

            if (time < list.getStartTime()) {
                if (i > 0) {
                    LyricLine list2 = (LyricLine)this.list.get(i - 1);
                    if (time - list2.getEndTime() < list.getStartTime() - time) {
                        return list2;
                    }

                    return list;
                }

                return list;
            }
        }

        return (LyricLine)this.list.get(this.list.size() - 1);
    }

    public int id_7637(long var1) {
        if (this.list.isEmpty()) {
            return -1;
        }

        for (int i = 0; i < this.list.size(); i++) {
            LyricLine list = (LyricLine)this.list.get(i);
            if (var1 >= list.getStartTime() && var1 <= list.getEndTime()) {
                return i;
            }

            if (var1 < list.getStartTime()) {
                return i > 0 ? i - 1 : 0;
            }
        }

        return this.list.size() - 1;
    }

    public static LyricsParser create(String text3, String text2, String text4, long var3) {
        if (!LauncherSession.isVerified()) {
            LauncherSession.markUnverified();
            throw null;
        }

        String text;
        if (text2 == null || text2.isEmpty()) {
            text = "Music Playing";
        } else if (text4 != null && !text4.isEmpty()) {
            text = text2 + " • " + text4;
        } else {
            text = text2;
        }

        long endTime = var3 > 0L ? var3 : 240000L;
        List words = id_8060(text, 0L, endTime);
        List list = List.of(new LyricLine(0L, endTime, text, words));
        return new LyricsParser(text3, text2, text4, var3, list, false);
    }

    private static List id_8060(String text, long startTime2, long endTime2) {
        ArrayList list = new ArrayList();
        String[] parts = text.trim().split("\\s+");
        if (parts.length != 0 && !parts[0].isEmpty()) {
            int var7 = 0;
            int[] values = new int[parts.length];

            for (int i = 0; i < parts.length; i++) {
                int partLength = Math.max(1, parts[i].length());
                values[i] = partLength;
                var7 += partLength;
            }

            long var20 = Math.max(400L, endTime2 - startTime2);
            long startTime = startTime2;

            for (int i = 0; i < parts.length; i++) {
                long var14 = Math.round((double)values[i] / var7 * var20);
                var14 = Math.max(120L, var14);
                long endTime = i == parts.length - 1 ? endTime2 : startTime + var14;
                list.add(new LyricWord(parts[i], startTime, endTime));
                startTime = endTime;
            }

            return list;
        } else {
            return list;
        }
    }

    private static int id_8050(TimedLyricText timedLyricText, TimedLyricText timedLyricText2) {
        return Long.compare(timedLyricText.time, timedLyricText2.time);
    }
}
