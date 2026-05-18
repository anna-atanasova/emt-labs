import axiosInstance from './axiosInstance';
import type { Host, CreateHostDto } from '../types';

const BASE = '/api/hosts';

const hostRepository = {
  getAll: () =>
    axiosInstance.get<Host[]>(BASE),

  getById: (id: number) =>
    axiosInstance.get<Host>(`${BASE}/${id}`),

  create: (data: CreateHostDto) =>
    axiosInstance.post<Host>(BASE, data),

  update: (id: number, data: CreateHostDto) =>
    axiosInstance.put<Host>(`${BASE}/${id}`, data),

  delete: (id: number) =>
    axiosInstance.delete(`${BASE}/${id}`),
};

export default hostRepository;
