import axiosInstance from './axiosInstance';
import type { Country, CreateCountryDto } from '../types';

const BASE = '/api/countries';

const countryRepository = {
  getAll: () =>
    axiosInstance.get<Country[]>(BASE),

  getById: (id: number) =>
    axiosInstance.get<Country>(`${BASE}/${id}`),

  create: (data: CreateCountryDto) =>
    axiosInstance.post<Country>(BASE, data),

  update: (id: number, data: CreateCountryDto) =>
    axiosInstance.put<Country>(`${BASE}/${id}`, data),

  delete: (id: number) =>
    axiosInstance.delete(`${BASE}/${id}`),
};

export default countryRepository;
