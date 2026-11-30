package Basices;

public class problem2 {
    public static void main(String[] args) {
        int [] boxes={3,2,1,0,9,8,3,1,0,1,2};
        //no of one's in an array
        int count =0;
        for(int i=0;i<boxes.length;i++){
            if(boxes[i]==1){
                count++;
            }
        }
        System.out.println(count);

    }
}
//prerequists we want to know varibles,datatypes,if statements,print/println wanted to know
