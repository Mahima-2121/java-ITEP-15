class Tile {
    int edgeLength;

    public Tile(int edgeLength) {
        this.edgeLength = edgeLength;
    }
}

class Floor {
    int length, width;

    public Floor(int length, int width) {
        this.length = length;
        this.width = width;
    }

    // Method to calculate total tiles required
    public int totalTiles(Tile t) {
        int areaFloor = length * width;
        int areaTile = t.edgeLength * t.edgeLength;
        return (int) Math.ceil((double) areaFloor / areaTile);
    }

    public static void main(String[] args) {
        Tile t = new Tile(2);  // edge length = 2
        Floor f = new Floor(20, 10); // floor length=20, width=10

        System.out.println("Total tiles required: " + f.totalTiles(t));
    }
}
