// This is the source code of "Block"

public class Block {
    public String name;

    public Item toItem() { // get item of block
        return new Item(this.name);
    }
}