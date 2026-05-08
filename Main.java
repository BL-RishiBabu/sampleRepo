package sampleRepo;
class Main{
    public static void main(String[] args) {
        int sec = 0;
        while(true) {
            sec += 1;
            System.out.println(sec + " sec done");
            try {
                Thread.sleep(1000);
            } catch(Exception er) {}
        }
    }
}
