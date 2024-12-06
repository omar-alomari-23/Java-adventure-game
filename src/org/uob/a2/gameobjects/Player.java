package org.uob.a2.gameobjects;

import java.util.ArrayList;

/**
 * Represents the player in the game, including their name, inventory, and equipment.
 *
 * <p>
 * The player can carry items and equipment, interact with the game world, and perform
 * actions using their inventory or equipment.
 * </p>
 */
public class Player {

    String name;
    ArrayList<Item> inventory;
    ArrayList<Equipment> equipment;
    int score;

    Player() {
        this.name = "Player";
        this.inventory = new ArrayList<>();
        this.equipment = new ArrayList<>();
        score = 0;
    }

    public Player(String name) {
        this.name = name;
        this.inventory = new ArrayList<>();
        this.equipment = new ArrayList<>();
        score = 0;
    }
    public int getScore()
    {
        return score;
    }
    public void setScore(int score)
    {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Item> getInventory() {
        return inventory;
    }

    public boolean hasItem(String itemName) {
        for (Item i : inventory) {
            if (i.getName().equals(itemName))

                return true;

        }
        return false;
    }
    public Item getItem(String itemName)
    {
        for (Item i : inventory) {
            if (i.getName().equals(itemName))
                return i;
        }
        return null;
    }
    public void addItem(Item item)
    {
        inventory.add(item);
    }
    public void removeItem(String itemName)
    {
        for (Item i : inventory) {
            if (i.getName().equals(itemName)) {
                inventory.remove(i);
                break;
            }
        }
    }
    public ArrayList<Equipment> getEquipment()
    {
        return equipment;
    }
    public boolean hasEquipment(String equipmentName)
    {
        for (Equipment e : equipment) {
            if (e.getName().equals(equipmentName))
                return true;
        }
        return false;
    }
    public Equipment getEquipment(String equipmentName)
    {
        for (Equipment e : equipment) {
            if (e.getName().equals(equipmentName))
                return e;
        }
        return null;
    }
    public void addEquipment(Equipment equipment)
    {
        this.equipment.add(equipment);
    }
    public void removeEquipment(String equipmentName)
    {
        for (Equipment e : equipment) {
            if (e.getName().equals(equipmentName)) {
                equipment.remove(e);
                break;
            }
        }
    }


    /**
     * Returns a string representation of the player's current state, including their name,
     * inventory, and equipment descriptions.
     *
     * @return a string describing the player, their inventory, and equipment
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Player Name: " + this.name + "\nInventory:\n");
        for (Item i : this.inventory) {
            out.append("- ").append(i.getDescription()).append("\n");
        }
        out.append("Equipment:\n");
        for (Equipment e : this.equipment) {
            out.append("- ").append(e.getDescription()).append("\n");
        }
        return out.toString();
    }
}
