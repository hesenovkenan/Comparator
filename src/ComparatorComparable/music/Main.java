package ComparatorComparable.music;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main{
    public static void main(String[] args) {

        List<MusicTrack> list = new ArrayList<>();
        list.add(new MusicTrack("a1", 1200));
        list.add(new MusicTrack("a2", 200));
        list.add(new MusicTrack("a3", 5000));

        Collections.sort(list);
        System.out.println(list);
    }
}