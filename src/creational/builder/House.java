package creational.builder;

public record House(String address, int number, int intNumber, String city, String state, String zip) {

//    Normally the Builder is extracted as an interface

    public static class HouseBuilder {
        private String address;
        private int number;
        private int intNumber;
        private String city;
        private String state;
        private String zip;

        public HouseBuilder setAddress(String address) {
            this.address = address;
            return this;
        }

        public HouseBuilder setNumber(int number) {
            this.number = number;
            return this;
        }

        public HouseBuilder setIntNumber(int intNumber) {
            this.intNumber = intNumber;
            return this;
        }

        public HouseBuilder setState(String state) {
            this.state = state;
            return this;
        }

        public HouseBuilder setCity(String city) {
            this.city = city;
            return this;
        }

        public HouseBuilder setZip(String zip) {
            this.zip = zip;
            return this;
        }

        public House build() {
            return new House(address, number, intNumber, city, state, zip);
        }
    }
}
