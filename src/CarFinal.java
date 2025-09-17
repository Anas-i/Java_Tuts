class CarFinal {

    final String model;
    final int modelYear;
    final boolean hasHatchback;

    CarFinal(String model, int modelYear, boolean hasHatchback){
        this.model = model;
        this.modelYear = modelYear;
        this.hasHatchback = hasHatchback;
    }

    @Override
    public String toString() {
        return "CarFinal{" +
                "model='" + model + '\'' +
                ", modelYear=" + modelYear +
                ", hasHatchback=" + hasHatchback +
                '}';
    }

    public static void main(String[] args) {
        CarFinal car1 = new CarFinal("Swift" , 2017, false);
        System.out.println(car1);
    }
}
