 class Player {
        String name;
        int age;

        Player(String n, int a) {
            name = n;
            age = a;
        }

        void show() {
            System.out.println("Player name: " + name);
            System.out.println("Age: " + age);
        }
    }

    class CricketPlayer extends Player {
        String type;

        CricketPlayer(String n, String t, int a) {
            super(n, a);
            type = t;
        }

        public void show() {
            super.show();
            System.out.println("Player type: " + type);
        }
    }

    class HockeyPlayer extends Player {
        String type;

        HockeyPlayer(String n, String t, int a) {
            super(n, a);
            type = t;
        }

        public void show() {
            super.show();
            System.out.println("Player type: " + type);
        }
    }

    class FootballPlayer extends Player {
        String type;

        FootballPlayer(String n, String t, int a) {
            super(n, a);
            type = t;
        }

        public void show() {
            super.show();
            System.out.println("Player type: " + type);
        }
    }

    public class Player123 {
        public static void main(String[] args) {
            CricketPlayer c = new CricketPlayer("Soham", "Cricket", 20);
            FootballPlayer f = new FootballPlayer("Aditya", "Football", 21);
            HockeyPlayer h = new HockeyPlayer("Vivek", "Hockey", 22);

            c.show();
            f.show();
            h.show();
        }
    }