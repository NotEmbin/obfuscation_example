package unobfuscated;// This is the decompiled, unobfuscated code of "Block"

public class Block {
    public String name;

    public Item toItem() {
        return new Item(this.name);
    }
}