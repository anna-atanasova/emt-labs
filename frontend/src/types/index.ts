export interface Country {
  id: number;
  name: string;
  continent: string;
}

export interface Host {
  id: number;
  createdAt: string;
  updatedAt: string;
  name: string;
  surname: string;
  country: Country;
}

export interface Accommodation {
  id: number;
  createdAt: string;
  updatedAt: string;
  name: string;
  category: Category;
  condition: Condition;
  numRooms: number;
  rented: boolean;
  host: Host;
}

export interface ActivityLog {
  id: number;
  accommodationName: string;
  eventTime: string;
  eventType: string;
}

export type Category = 'ROOM' | 'HOUSE' | 'FLAT' | 'APARTMENT' | 'HOTEL' | 'MOTEL';
export type Condition = 'GOOD' | 'BAD';
export type Role = 'USER' | 'ADMINISTRATOR';

export interface AuthResponse {
  token: string;
  username: string;
  role: Role;
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface RegisterRequest {
  username: string;
  password: string;
  role: Role;
}

export interface PageResponse<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
}

export interface CreateAccommodationDto {
  name: string;
  category: Category;
  condition: Condition;
  numRooms: number;
  hostId: number;
}

export interface CreateHostDto {
  name: string;
  surname: string;
  countryId: number;
}

export interface CreateCountryDto {
  name: string;
  continent: string;
}
