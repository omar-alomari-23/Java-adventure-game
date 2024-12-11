package org.uob.a2.gameobjects;

import java.util.ArrayList;

public class Room extends GameObject {
    ArrayList<Item> items;
    ArrayList<Equipment> equipment;
    ArrayList<Feature> features;
    ArrayList<Exit> exits;

    public Room() {
        super();
        this.items = new ArrayList<>();
        this.equipment = new ArrayList<>();
        this.features = new ArrayList<>();
        this.exits = new ArrayList<>();
    }

    public Room(String id, String name, String description, boolean hidden) {
        super(id, name, description, hidden);
        this.items = new ArrayList<>();
        this.equipment = new ArrayList<>();
        this.features = new ArrayList<>();
        this.exits = new ArrayList<>();
    }

    public ArrayList<Exit> getExits() {
        return exits;
    }

    public void addExit(Exit exit) {
        exits.add(exit);
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public Item getItem(String id) {
        for (Item i : items) {
            if (i.getId().equals(id))
                return i;
        }
        return null;
    }

    public Item getItemByName(String name) {
        for (Item i : items) {
            if (i.getName().equals(name))
                return i;
        }
        return null;
    }

    public Feature getFeatureByName(String name) {
        for (Feature f : features) {
            if (f.getName().equals(name))
                return f;
        }
        return null;
    }

    public ArrayList<Equipment> getEquipments() {
        return equipment;
    }

    public Equipment getEquipmentByName(String name) {
        for (Equipment e : equipment) {
            if (e.getName().equals(name))
                return e;
        }
        return null;
    }

    public Equipment getEquipment(String id) {
        for (Equipment e : equipment) {
            if (e.getId().equals(id))
                return e;
        }
        return null;
    }

    public Exit getExit(String id) {
        for (Exit e : exits) {
            if (e.getId().equals(id))
                return e;
        }
        return null;
    }

    public Exit getExitByName(String name) {
        for (Exit e : exits) {
            if (e.getName().equals(name))
                return e;
        }
        return null;
    }

    public void addEquipment(Equipment equipment) {
        this.equipment.add(equipment);
    }

    public void removeEquipment(Equipment equipment) {
        this.equipment.remove(equipment);
    }

    public Feature getFeature(String id) {
        for (Feature f : features) {
            if (f.getId().equals(id))
                return f;
        }
        return null;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public ArrayList<Feature> getFeatures() {
        return features;
    }

    public ArrayList<GameObject> getAll() {
        ArrayList<GameObject> all = new ArrayList<>();
        all.addAll(items);
        all.addAll(equipment);
        all.addAll(features);
        all.addAll(exits);
        return all;
    }

    public void addFeature(Feature feature) {
        features.add(feature);
    }

    public boolean hasItem(String itemName) {
        for (Item i : items) {
            if (i.getName().equals(itemName))
                return true;
        }
        return false;
    }

    public boolean hasEquipment(String name) {
        for (Equipment e : equipment) {
            if (e.getName().equals(name))
                return true;
        }
        return false;
    }

    public String displayRoom() {
        String out = "[" + id + "] Room: " + name + "\nDescription: " + description + "\nThe Exits: ";
        for (Exit e : this.exits) {
            out += "Exit: " + e.getName() + " , Next Room: " + e.getNextRoom() + "\n";
        }
        return out + "\n";
    }

    public String getFormattedContents() {
        StringBuilder itemsOutput = new StringBuilder("Items:\n");
        StringBuilder equipmentOutput = new StringBuilder("Equipment:\n");

        if (!this.items.isEmpty()) {
            for (Item item : this.items) {
                itemsOutput.append("- ").append(item.getName()).append(": ").append(item.getDescription()).append("\n");
            }
        } else {
            itemsOutput.append("None\n");
        }

        if (!this.equipment.isEmpty()) {
            for (Equipment equipment : this.equipment) {
                equipmentOutput.append("- ").append(equipment.getName()).append(": ").append(equipment.getDescription()).append("\n");
            }
        } else {
            equipmentOutput.append("None\n");
        }

        return "Room Name: " + this.getName() + "\n" +
               "Room Description: " + this.getDescription() + "\n\n" +
               itemsOutput.toString() + "\n" + equipmentOutput.toString();
    }

    public String getItemsOnly() {
        StringBuilder itemsOutput = new StringBuilder("Items:\n");
        if (!this.items.isEmpty()) {
            for (Item item : this.items) {
                itemsOutput.append("- ").append(item.getName()).append(": ").append(item.getDescription()).append("\n");
            }
        } else {
            itemsOutput.append("None\n");
        }
        return itemsOutput.toString();
    }

    @Override
    public String toString() {
        String out = "[" + id + "] Room: " + name + "\nDescription: " + description + "\nIn the room there is: ";
        for (Item i : this.items) {
            out += i + "\n";
        }
        for (Equipment e : this.equipment) {
            out += e + "\n";
        }
        for (Feature f : this.features) {
            out += f + "\n";
        }
        for (Exit e : this.exits) {
            out += e + "\n";
        }
        return out + "\n";
    }
}


