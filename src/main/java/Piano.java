public class Piano implements Playable {

    @Override
    public void play(int stringCount) {
        System.out.println("Пианино играет. Используется " + stringCount + " струн");
    }

    public void startPlaying() {

        int count = InstrumentInfo.StringCount.PIANO.getCount();
        play(count);
    }
}

