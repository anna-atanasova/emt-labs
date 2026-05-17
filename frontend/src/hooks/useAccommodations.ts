import { useState, useCallback } from 'react';
import accommodationRepository from '../repository/accommodationRepository';
import type { Accommodation, CreateAccommodationDto, PageResponse } from '../types';

export function useAccommodations() {
  const [data, setData] = useState<PageResponse<Accommodation> | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const fetchAll = useCallback(async (page = 0, size = 10, sortBy = 'name', sortDir = 'asc') => {
    setLoading(true);
    setError(null);
    try {
      const res = await accommodationRepository.getAll(page, size, sortBy, sortDir);
      setData(res.data);
    } catch {
      setError('Failed to load accommodations');
    } finally {
      setLoading(false);
    }
  }, []);

  const create = useCallback(async (dto: CreateAccommodationDto) => {
    await accommodationRepository.create(dto);
    await fetchAll();
  }, [fetchAll]);

  const update = useCallback(async (id: number, dto: CreateAccommodationDto) => {
    await accommodationRepository.update(id, dto);
    await fetchAll();
  }, [fetchAll]);

  const remove = useCallback(async (id: number) => {
    await accommodationRepository.delete(id);
    await fetchAll();
  }, [fetchAll]);

  const markAsRented = useCallback(async (id: number) => {
    await accommodationRepository.markAsRented(id);
    await fetchAll();
  }, [fetchAll]);

  return { data, loading, error, fetchAll, create, update, remove, markAsRented };
}
