export interface MenuItem {
  title: string;
  route: string;
}

export interface LoginResponse {
  username: string;
  role: string;
  token: string;
  menuItems: MenuItem[];
}

export interface LoginRequest {
  loginId: string;
  password: string;
}
