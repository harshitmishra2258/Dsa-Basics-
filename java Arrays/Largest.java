public class Largest {
    public static int Largest(int Student[]) {
        int largest=Integer.MIN_VALUE;
        for (int i = 0; i < Student.length; i++) {
            if (largest<Student[i]){
                largest=Student[i];
            
            }
            

            
        }
        return largest;
    }
    public static void main(String[] args) {
        int Student[] ={12331,123123,23133};
        System.out.println("the largest from students is "+Largest(Student));

        
    }
    
}
