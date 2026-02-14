package org.example.entities;

import org.example.enums.Size;

public class Locker {
    private final String id;
    private final Size lockerSize;
    private boolean isFree;

    public Locker(String id,Size lockerSize,boolean isFree){
        this.id=id;
        this.lockerSize=lockerSize;
        this.isFree=isFree;
    }

    public String getId() {
        return id;
    }

    public Size getLockerSize() {
        return lockerSize;
    }

    public boolean isFree() {
        return isFree;
    }

    public void setFree(boolean free) {
        isFree = free;
    }
}
