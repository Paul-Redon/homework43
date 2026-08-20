//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int age = 18;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать");
        }

        int temp = 5;
        if (temp < 5) {
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temp + " градусов, можно идти без шапки");
        }

        int speed = 60;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + " км/ч, то придется заплатить штраф");
        } else {
            System.out.println("Если скорость " + speed + " км/ч, то можно ездить спокойно");
        }
        int year = 5;
        if (year >= 2 && year <= 6) {
            System.out.println("Если возраст человека равен " + year + ", то ему нужно ходить в детский сад");
        } else {
            System.out.println("Возраст " + year + " лет не относится к заданной возрастной группе (2–6 лет).");
        }

        int year1 = 14;
        if (year1 >= 7 && year1 <= 17) {
            System.out.println("Если возраст человека равен " + year1 + ", то ему нужно ходить в школу");
        } else {
            System.out.println("Если возраст человека равен " + year1 + ", то ему нужно ходить в другое учреждение (возраст не относится к диапазону 7–17 лет)");
        }

        int year2 = 21;
        if (year2 >= 18 && year2 <= 24) {
            System.out.println("Если возраст человека равен " + year2 + ", то ему нужно ходить в университет");
        } else {
            System.out.println("Если возраст человека равен " + year2 + ", то ему нужно ходить в другое учреждение (возраст не относится к диапазону 18–24)");
        }
        int year3 = 29;
        if (year3 > 24) {
            System.out.println("Если возраст человека равен " + year3 + ", то ему нужно ходить на работу");
        } else {
            System.out.println("Если возраст человека равен " + year3 + ", то ему нужно ходить в другое учреждение (возраст не относится к диапазону > 24)");
        }
        int year4 = 2;
        if (year4 < 5) {
            System.out.println("Если возраст ребенка равен " + year4 + ", то ему нельзя кататься на аттракционе");
        } else if (year4 > 5 && year4 <= 14) {
            System.out.println("Если возраст ребенка равен " + year4 + ", то ему можно кататься на аттракционе в сопровождении взрослого");
        } else if (year4 > 14) {
            System.out.println("Если возраст ребенка равен " + year4 + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }
        int seatCapacity = 60;
        int fullCapacity = 102;
        int passengers = 72;
        if (passengers < seatCapacity) {
            System.out.println("Если в вагоне " + passengers + " пассажиров, то в вагоне есть сидячее место");
        } else if (passengers < fullCapacity) {
            System.out.println("Если в вагоне " + passengers + " пассажиров, то в вагоне есть стоячее место");
        } else {
            System.out.println("Если в вагоне " + passengers + " пассажиров, то вагон уже полностью забит");
        }
        int one = 1;
        int two = 2;
        int three = 3;
        if (one >= two && one >= three) {
            System.out.println("Число " + one + " больше двух других чисел");
        } else if (two >= one && two >= three) {
            System.out.println("Число " + two + " больше двух других чисел");
        } else {
            System.out.println("Число " + three + " больше двух других чисел");
        }
    }
}