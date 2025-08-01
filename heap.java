package minheap;
import java.util.*;

public class heap {
    public List<Integer> tree;

    public heap() {
        this.tree = new ArrayList<>();
    }

    public void insert(int data) {
        System.out.println(data+ " got inserted:- ");
        this.tree.add(data);
        this.balance(this.tree.size() - 1);
        for (int i = 0; i < this.tree.size(); i++) {
            System.out.print(this.tree.get(i)+" ");
        }
        System.out.println();
    }

    public void balance(int index) {
        int parentindex = (index - 1) / 2;
        while (index > 0 && index < this.tree.size() && this.tree.get(index) < this.tree.get(parentindex)) {
            swapnodes(index, parentindex);
            index = parentindex;
            parentindex = (index - 1) / 2;
        }
    }

    private void swapnodes(int i, int j) {
        System.out.println(this.tree.get(i)+" and "+ this.tree.get(j) +" swapped");
        int temp = this.tree.get(i);
        this.tree.set(i, this.tree.get(j));
        this.tree.set(j, temp);
    }

    public static void main(String[] args) {
        heap minheap=new heap();
        minheap.insert(7);
        minheap.insert(10);
        minheap.insert(11);
        minheap.insert(6);
    }
}
