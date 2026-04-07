package entity;

class IdGenerator {

    private int id = 0;

    public int nextId(){
        return id++;
    }


}
