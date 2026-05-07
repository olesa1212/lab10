void main() {
    Veterinar vet = new Veterinar();
    Dog dog = new Dog("Мясо", "Будка", "Бульдог");
    Cat cat = new Cat("Кошачий корм", "Дом", "Рыжий");
    Horse horse = new Horse("Яблоки", "Конюшня", 10);
    vet.treatAnimals(dog);
    vet.treatAnimals(cat);
    vet.treatAnimals(horse);
}
class Animal{
    String food;
    String location;
    Animal(String food, String location){
        this.food = food;
        this.location = location;
    }
    void makeNoise(){
        System.out.println("Живоное издает звук");
    }
    void eat(){
        System.out.println("Живоное ест" + this.food);
    }
    void sleep(){
        System.out.println("Живоное спит");
    }
}
class Dog extends Animal{
    String br;
    Dog(String food, String location, String breed{
        super(food, location);
        this.br = br;
    }
    @Override
    void makeNoise() {
        System.out.println("Собака лает");
    }
    @Override
    void eat() {
        System.out.println("Собака ест" + this.food);
    }
    @Override
    void sleep() {
        System.out.println("Собака спит");
    }
}
class Cat extends Animal{
    String color;
    Cat(String food, String location, String color){
        super(food, location);
        this.color = color;
    }
    @Override
    void makeNoise() {
        System.out.println("Кот мяукает");
    }
    @Override
    void eat() {
        System.out.println("Кот ест" + this.food);
    }
    @Override
    void sleep() {
        System.out.println("Кот спит");
    }
}
class Horse extends Animal{
    int speed;
    Horse(String food, String location, int speed){
        super(food, location);
        this.speed = speed;
    }
    @Override
    void makeNoise() {
        System.out.println("Лошадь издает звук");
    }
    @Override
    void eat() {
        System.out.println("Лошадь ест" + this.food);
    }
    @Override
    void sleep() {
        System.out.println("Лошадь спит");
    }
}
class Veterinar{
    void treatAnimals(Animal animal){
        System.out.println("Еда: " + animal.food + ", Локация: " + animal.location);
    }
}
