import { useState, useCallback } from 'react';
import countryRepository from '../repository/countryRepository';
import type { Country, CreateCountryDto } from '../types';

export function useCountries() {
  const [countries, setCountries] = useState<Country[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const fetchAll = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const res = await countryRepository.getAll();
      setCountries(res.data);
    } catch {
      setError('Failed to load countries');
    } finally {
      setLoading(false);
    }
  }, []);

  const create = useCallback(async (dto: CreateCountryDto) => {
    await countryRepository.create(dto);
    await fetchAll();
  }, [fetchAll]);

  const update = useCallback(async (id: number, dto: CreateCountryDto) => {
    await countryRepository.update(id, dto);
    await fetchAll();
  }, [fetchAll]);

  const remove = useCallback(async (id: number) => {
    await countryRepository.delete(id);
    await fetchAll();
  }, [fetchAll]);

  return { countries, loading, error, fetchAll, create, update, remove };
}
