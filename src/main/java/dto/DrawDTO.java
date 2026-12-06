package dto;

//くじ引きの情報をDAOとService間で受け渡すDTOクラス
public class DrawDTO {
	private int id;
	private String name;
	private int userId;

	public DrawDTO(int id, String name, int userId) {
		super();
		this.id = id;
		this.name = name;
		this.userId = userId;
	}
	
	public DrawDTO(String name, int userId) {
		super();
		this.name = name;
		this.userId = userId;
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

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}
}
