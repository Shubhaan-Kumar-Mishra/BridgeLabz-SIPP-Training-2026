class RaviProblem {

    String name;
    int age;
    String rank;
    double salary;
    float fees;

    @java.lang.Override
    public java.lang.String toString() {
        return "RaviProblem{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", rank='" + rank + '\'' +
                ", salary=" + salary +
                ", fees=" + fees +
                '}';
    }

    public RaviProblem(String name, int age, String rank, double salary, float fees) {
        this.name = name;
        this.age = age;
        this.rank = rank;
        this.salary = salary;
        this.fees = fees;






    }

    public static void main(String[] args) {

        RaviProblem r = new RaviProblem("Sahil", 25, "master", 1800000.00, 13423989f);

        System.out.println(r.name);
    }
}