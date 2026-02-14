package org.example;

import org.example.entities.Locker;
import org.example.enums.Size;

import java.util.*;

public class LockerManager {
    private Map<String, TreeMap<String, Locker>> lockers;
    private Map<String,Locker> lockerMap;
    private Set<String> sizes;

    public LockerManager() {
        this.lockers=new HashMap<>();
        lockerMap=new HashMap<>();
        sizes=new HashSet<>();
        sizes.addAll(List.of("S","M","L","XL","XXL"));
    }

    public void addSlot(String size) {
        if(!sizes.contains(size)){
            return;
        }
        TreeMap<String,Locker> sameSizeLocker=lockers.get(size);
        int len=0;
        if(sameSizeLocker!=null){
            len=sameSizeLocker.size();
        }
        len++;
        Locker locker=new Locker(size+""+len, Size.valueOf(size),true);
        lockerMap.put(locker.getId(),locker);
        if(sameSizeLocker==null){
            lockers.put(size,new TreeMap<>());
        }
        lockers.get(size).put(locker.getId(),locker);
    }

    public String findSlot(String size) {
        TreeMap<String,Locker> sameSizeLocker=lockers.get(size);
        if(sameSizeLocker==null){
            return "";
        }

        for(Map.Entry<String,Locker> me: sameSizeLocker.entrySet()){
            String key=me.getKey();
            Locker val=me.getValue();
            if(val.isFree()){
                return key;
            }
        }
        return "";
    }

    public boolean occupySlot(String lockerId) {
        Locker locker=lockerMap.get(lockerId);
        if(locker==null || locker.isFree()==false){
            return false;
        }
        locker.setFree(false);

        return true;
    }

    public boolean freeSlot(String lockerId) {
        Locker locker=lockerMap.get(lockerId);
        if(locker==null || locker.isFree()==true){
            return false;
        }
        locker.setFree(true);

        return true;
    }
}
