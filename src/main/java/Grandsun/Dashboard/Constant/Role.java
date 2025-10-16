package Grandsun.Dashboard.Constant;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Role {
    ADMIN("ROLE_ADMIN", "관리자"),
    EDITOR("ROLE_EDITOR", "참여자"),
    READER("ROLE_READER", "사용자"),
    USER("ROLE_USER", "사용자");

    private final String key;
    private final String title;
}
