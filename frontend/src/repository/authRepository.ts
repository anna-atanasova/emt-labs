import axiosInstance from './axiosInstance';
import type { AuthResponse, LoginRequest, RegisterRequest } from '../types';

const authRepository = {
  login: (data: LoginRequest) =>
    axiosInstance.post<AuthResponse>('/api/auth/login', data),

  register: (data: RegisterRequest) =>
    axiosInstance.post<AuthResponse>('/api/auth/register', data),
};

export default authRepository;
