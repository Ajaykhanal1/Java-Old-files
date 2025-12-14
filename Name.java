public class Name {
    public static void main (String[]args){
        String name="Ajay khanal";
        System.out.println("Using for loop");
        for(int i=0; i<10;i++){
            System.out.println(+i+" " +name);
        }
        System.out.println("using while loop .");
        int j = 0;
        while (j<10) {
            System.out.println(+j+" " +name);
            j++;
        }
        System.out.println("using dowhile loop .");
        int k = 0;
        do{
            System.out.println(+k+" " +name);
            k++;
        } while(k<10);
    }
    
}
