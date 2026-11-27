package domain;

public class DrawTarget {
	int id;
	String name;
	int drawId;

	public DrawTarget(int id, String name, int drawId) {
		super();
		this.id = id;
		this.name = name;
		this.drawId = drawId;
	}
	
	public DrawTarget(String name, int drawId) {
		super();
		this.name = name;
		this.drawId = drawId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getDrawId() {
		return drawId;
	}

	public void setDrawId(int drawId) {
		this.drawId = drawId;
	}

}
