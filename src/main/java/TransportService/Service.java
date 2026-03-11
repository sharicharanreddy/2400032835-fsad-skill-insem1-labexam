package TransportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportServiceImpl implements TransportService
{
    @Autowired
    private TransportRepository repository;

    @Override
    public Transport addTransport(Transport transport)
    {
        return repository.save(transport);
    }

    @Override
    public void deleteTransport(int id)
    {
        repository.deleteById(id);
    }
}