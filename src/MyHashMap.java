import java.util.LinkedList;

public class MyHashMap {
    LinkedList<MyMapNode>[] table=new LinkedList[10];
    MyHashMap(){
        for (int i=0;i<10;i++) {
            table[i]=new LinkedList<>();
        }
    }
    void put(String key) {
        int index=key.hashCode()%10;
        if (index<0){
            index=-index;
        }
        for (int i=0;i<table[index].size();i++) {
            MyMapNode node=table[index].get(i);
            if (node.key.equals(key)) {
                node.value++;
                return;
            }
        }
        table[index].add(new MyMapNode(key,1));
    }
    void remove(String key) {
        int index=key.hashCode()%10;
        if (index<0) {
            index=-index;
        }
        for (int i=0;i<table[index].size();i++) {
            MyMapNode node=table[index].get(i);
            if (node.key.equals(key)) {
                table[index].remove(i);
                return;
            }
        }
    }
    void display() {
        for (int i=0;i<10;i++) {
            for (int j=0;j<table[i].size();j++) {
                MyMapNode node=table[i].get(j);
                System.out.println(node.key+" : "+node.value);
            }
        }
    }
}
