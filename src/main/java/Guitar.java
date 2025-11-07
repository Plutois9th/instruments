public class Guitar implements Playable {


    @Override
    public void play(int stringCount) {
        System.out.println("Гитара играет. Используется " + stringCount + " струн");
    }

    public void startPlaying() {

        int count = InstrumentInfo.StringCount.GUITAR.getCount();
        play(count);
    }
}

