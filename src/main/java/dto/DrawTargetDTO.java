package dto;

//抽選対象の情報をDAOとService間で受け渡すDTOクラス
public class DrawTargetDTO {
	private int id;
	private String name;
	private int drawId;

	public DrawTargetDTO(int id, String name, int drawId) {
		super();
		this.id = id;
		this.name = name;
		this.drawId = drawId;
	}
	
	public DrawTargetDTO(String name, int drawId) {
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
