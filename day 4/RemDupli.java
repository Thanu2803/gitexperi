//package day

import java.awt.List;

4;

public class RemDupli {
    static List<Integer> deDeuplicator(List<Integer>integerList){
        List<Integer>newIntegerList = new ArrayList<Integer>();

        for(Integer integer : integerList){
            if(!newIntegerList.contains(integer))
                newIntegerList.add(integer);
        }
        return newIntegerList;
    }
    
}
