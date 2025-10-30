package remapped;// This is the decompiled, remapped version of "Item"

public class Item {
    public static final int MAX_STACK_SIZE = 64;
    public int maxStackSize = 64;
    public String name;

    public Item(String p1) {
        this.name = p1;
    }

    public ItemStack getStack() {
        return new ItemStack(this, 1);
    }

    public int getMaxStackSize() {
        return this.maxStackSize;
    }
}