import java.util.*;

class Transaction {
    int id;
    int amount;
    String merchant;

    Transaction(int id,int amount,String merchant){
        this.id=id;
        this.amount=amount;
        this.merchant=merchant;
    }
}

public class TwoSumFraud {

    public static void findTwoSum(List<Transaction> list,int target){

        HashMap<Integer,Transaction> map=new HashMap<>();

        for(Transaction t:list){

            int complement=target-t.amount;

            if(map.containsKey(complement)){
                Transaction other=map.get(complement);
                System.out.println("(" + other.id + "," + t.id + ")");
            }

            map.put(t.amount,t);
        }
    }

    public static void main(String[] args){

        List<Transaction> transactions=new ArrayList<>();

        transactions.add(new Transaction(1,500,"StoreA"));
        transactions.add(new Transaction(2,300,"StoreB"));
        transactions.add(new Transaction(3,200,"StoreC"));

        findTwoSum(transactions,500);
    }
}