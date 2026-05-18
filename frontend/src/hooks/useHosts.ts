import { useState, useCallback } from 'react';
import hostRepository from '../repository/hostRepository';
import type { Host, CreateHostDto } from '../types';

export function useHosts() {
  const [hosts, setHosts] = useState<Host[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const fetchAll = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const res = await hostRepository.getAll();
      setHosts(res.data);
    } catch {
      setError('Failed to load hosts');
    } finally {
      setLoading(false);
    }
  }, []);

  const create = useCallback(async (dto: CreateHostDto) => {
    await hostRepository.create(dto);
    await fetchAll();
  }, [fetchAll]);

  const update = useCallback(async (id: number, dto: CreateHostDto) => {
    await hostRepository.update(id, dto);
    await fetchAll();
  }, [fetchAll]);

  const remove = useCallback(async (id: number) => {
    await hostRepository.delete(id);
    await fetchAll();
  }, [fetchAll]);

  return { hosts, loading, error, fetchAll, create, update, remove };
}
