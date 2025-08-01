package minheap;
import java.util.*;

public class maxheap {
    public List<Integer> tree;
    public maxheap()
    {
        tree=new ArrayList<>();
    }
    public void insert(int data)
    {
        System.out.println(data+" is inserted.");
        this.tree.add(data);
        this.balance(this.tree.size()-1);
        for(int i=0;i<this.tree.size();i++)
        {
            System.out.print(this.tree.get(i)+" ");
        }
        System.out.println();
    }
    public void balance(int index)
    {
        int parentindex=(index-1)/2;
        while(index>0 && index<this.tree.size() && this.tree.get(index)>this.tree.get(parentindex))
        {
            swap(index,parentindex);
            index=parentindex;
            parentindex=(index-1)/2;
        }
    }
    private void swap(int i,int j)
    {
        System.out.println("swapped "+i+" and "+j);
        int temp=this.tree.get(i);
        this.tree.set(i,this.tree.get(j));
        this.tree.set(j,temp);
    }
    public static void main(String[] args) {
        maxheap mp=new maxheap();
        mp.insert(20);
        mp.insert(15);
        mp.insert(30);
        mp.insert(5);
        mp.insert(10);
        mp.insert(25);
        mp.insert(40);
        
    }
}
