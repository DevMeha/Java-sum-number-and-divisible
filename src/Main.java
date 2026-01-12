class Main {
    public static void main() {

        int sumNumber = 0;
        int count = 0;
        for (int i = 1; i<=1000; i++){



            if(i % 3 ==0 && i % 5==0){


                System.out.println("Znaleziono liczbe podzielna przez 3 i 5 " + i);

                sumNumber += i;
                count +=1;


            }
            if (count == 5){
                break;




            }







        }

        System.out.println("Suma liczb znalezionych :" + count  + " Suma liczb : " + sumNumber);








    }





}