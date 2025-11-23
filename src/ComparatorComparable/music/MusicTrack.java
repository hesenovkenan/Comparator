package ComparatorComparable.music;

public class MusicTrack  implements Comparable<MusicTrack>{//yeni

    String title;
    int duration;

//    @Override //yeni
//    public int compareTo(MusicTrack other) {
//        return Integer.compare(this.duration, other.duration);
//    }

    public MusicTrack(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "MusicTrack{" +
                "title='" + title + '\'' +
                ", duration=" + duration +
                '}';
    }

    @Override
    public int compareTo(MusicTrack other) {
        return  Integer.compare(this.duration, other.duration);
    }
}
