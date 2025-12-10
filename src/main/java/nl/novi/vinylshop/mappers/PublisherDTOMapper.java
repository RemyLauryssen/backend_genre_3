package nl.novi.vinylshop.mappers;

import nl.novi.vinylshop.dtos.publisher.PublisherRequestDTO;
import nl.novi.vinylshop.dtos.publisher.PublisherResponseDTO;
import nl.novi.vinylshop.entities.PublisherEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PublisherDTOMapper implements DTOMapper<PublisherResponseDTO, PublisherRequestDTO, PublisherEntity> {

    @Override
    public PublisherResponseDTO mapToDTO(PublisherEntity model) {
        var result = new PublisherResponseDTO();
        result.setId(model.getId());
        result.setName(model.getName());
        result.setAddress(model.getAddress());
        result.setContactDetails(model.getContactDetails());
        return result;
    }

    @Override
    public List<PublisherResponseDTO> mapToDTO(List<PublisherEntity> models) {
        var result = new ArrayList<PublisherResponseDTO>();
        for (PublisherEntity model : models) {
            result.add(mapToDTO(model));
        }
        return result;
    }

    @Override
    public PublisherEntity mapToEntity(PublisherRequestDTO publisherModel) {
        var result = new PublisherEntity();
        result.setName(publisherModel.getName());
        result.setAddress(publisherModel.getAddress());
        result.setContactDetails(publisherModel.getContactDetails());
        return result;
    }
}
