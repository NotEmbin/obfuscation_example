package remapped;// This is the decompiled, remapped version of "Block"

public class Block {
    public String name;

    public Item toItem() {
        return new Item(this.name);
    }
}