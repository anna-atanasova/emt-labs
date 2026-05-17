import axiosInstance from './axiosInstance';
import type { Accommodation, CreateAccommodationDto, PageResponse } from '../types';

const BASE = '/api/accommodations';

const accommodationRepository = {
  getAll: (page = 0, size = 10, sortBy = 'name', sortDir = 'asc') =>
    axiosInstance.get<PageResponse<Accommodation>>(BASE, {
      params: { page, size, sortBy, sortDir },
    }),

  getById: (id: number) =>
    axiosInstance.get<Accommodation>(`${BASE}/${id}`),

  getWithDetails: (id: number) =>
    axiosInstance.get<Accommodation>(`${BASE}/${id}/details`),

  create: (data: CreateAccommodationDto) =>
    axiosInstance.post<Accommodation>(BASE, data),

  update: (id: number, data: CreateAccommodationDto) =>
    axiosInstance.put<Accommodation>(`${BASE}/${id}`, data),

  delete: (id: number) =>
    axiosInstance.delete<Accommodation>(`${BASE}/${id}`),

  markAsRented: (id: number) =>
    axiosInstance.post<Accommodation>(`${BASE}/${id}/rent`),
};

export default accommodationRepository;
