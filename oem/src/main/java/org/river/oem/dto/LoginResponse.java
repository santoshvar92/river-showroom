package org.river.oem.dto;

import java.util.List;

public record LoginResponse (String loginId,String name, String role, String token, List<MenuItem> menuItems){}