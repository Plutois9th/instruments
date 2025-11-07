public class InstrumentInfo {
    public enum StringCount {
        GUITAR(6),
        PIANO(88);

        private final int count;

        StringCount(int count) {
            this.count = count;
        }

        public int getCount() {
            return count;
        }
    }
}
