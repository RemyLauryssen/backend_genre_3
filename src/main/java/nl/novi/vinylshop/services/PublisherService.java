package nl.novi.vinylshop.services;

import jakarta.persistence.EntityNotFoundException;
import nl.novi.vinylshop.dtos.genre.GenreRequestDTO;
import nl.novi.vinylshop.dtos.genre.GenreResponseDTO;
import nl.novi.vinylshop.dtos.publisher.PublisherRequestDTO;
import nl.novi.vinylshop.dtos.publisher.PublisherResponseDTO;
import nl.novi.vinylshop.entities.GenreEntity;
import nl.novi.vinylshop.entities.PublisherEntity;
import nl.novi.vinylshop.mappers.PublisherDTOMapper;
import nl.novi.vinylshop.repositories.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PublisherService{

    private final PublisherRepository publisherRepository;
    private final PublisherDTOMapper publisherDTOMapper;

    public PublisherService(PublisherRepository publisherRepository, PublisherDTOMapper publisherDTOMapper) {
        this.publisherRepository = publisherRepository;
        this.publisherDTOMapper = publisherDTOMapper;
    }

    public List<PublisherResponseDTO> findAllPublishers() {
        return publisherDTOMapper.mapToDTO(publisherRepository.findAll());
    }

    public PublisherResponseDTO findPublisherById(Long id) throws EntityNotFoundException {
        PublisherEntity publisherEntity = getPublisherEntity(id);
        return publisherDTOMapper.mapToDTO(publisherEntity);
    }

    public PublisherResponseDTO createPublisher(PublisherRequestDTO publisherModel) {
        PublisherEntity publisherEntity = publisherDTOMapper.mapToEntity(publisherModel);
        publisherEntity = publisherRepository.save(publisherEntity);
        return publisherDTOMapper.mapToDTO(publisherEntity);
    }


    public PublisherResponseDTO updatePublisher(Long id, PublisherRequestDTO publisherModel) throws EntityNotFoundException {
        PublisherEntity existingPublisherEntity = getPublisherEntity(id);

        existingPublisherEntity.setName(publisherModel.getName());
        existingPublisherEntity.setAddress(publisherModel.getAddress());
        existingPublisherEntity.setContactDetails(publisherModel.getContactDetails());
        existingPublisherEntity = publisherRepository.save(existingPublisherEntity);
        return publisherDTOMapper.mapToDTO(existingPublisherEntity);
    }

    private PublisherEntity getPublisherEntity(Long id) {
    return publisherRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Publisher " + id + " not found"));
    }

    public void deletePublisher(Long id) {
        publisherRepository.deleteById(id);
    }

    public PublisherResponseDTO getPublisherById(Long id) throws EntityNotFoundException {
        PublisherEntity publisherEntity = getPublisherEntity(id);
        return publisherDTOMapper.mapToDTO(publisherEntity);
    }
}