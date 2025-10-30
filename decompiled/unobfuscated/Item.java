package unobfuscated;// This is the decompiled, unobfuscated code of "Item"

public class Item {
    public static final int MAX_STACK_SIZE = 64;
    public int maxStackSize = 64;
    public String name;

    public Item(String name) {
        this.name = name;
    }

    public ItemStack getStack() {
        return new ItemStack(this, 1);
    }

    public int getMaxStackSize() {
        return this.maxStackSize;
    }
}