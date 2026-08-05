export interface ParentUser {
  id: number;
  name: string;
}

export interface ParentUser {
  id: number;
  name: string;
  phoneNumber: string;
}

export interface Store {
  id: number;
  storeCode: string;
  storeName: string;
}

export interface UserCreationPageResponse {
  roles: string[];
  parentUsers: ParentUser[];
  stores: Store[];
}

export interface RegisterRequest {
  username: string;
  password: string;
  role: string;
  phoneNumber: string;
  parentUserName: string;
  storeId: number | null;
  emailId: string;
}

export interface UserRecord {
  name: string;
  role: string;
}
