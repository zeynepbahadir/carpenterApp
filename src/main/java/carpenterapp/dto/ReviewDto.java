package carpenterapp.dto;

public class ReviewDto {
    private Long id;
    private String text;
    private Integer rate;
    private String username;

    public ReviewDto() {}

    public ReviewDto(Long id, String text, Integer rate, String username) {
        this.id = id;
        this.text = text;
        this.rate = rate;
        this.username = username;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Integer getRate() { return rate; }
    public void setRate(Integer rate) { this.rate = rate; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
