package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
import com.dksys.sps.model.Proposal;
import com.dksys.sps.model.ProposalDto;
import com.dksys.sps.model.ProposalImage;
import com.dksys.sps.repository.ProposalRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Log4j2
@RequiredArgsConstructor
@Service
public class ProposalService {

    private final ProposalRepository repository;

    private final ModelMapper modelMapper;

    private final FileService fileService;

    public List<Proposal> findAll() {
        List<Proposal> members = new ArrayList<>();
        repository.findAll().forEach(e -> members.add(e));
        return members;
    }

    public Optional<Proposal> findById(Long mbrNo) {
        Optional<Proposal> member = repository.findById(mbrNo);
        return member;
    }

    public void deleteById(Long mbrNo) {
        repository.deleteById(mbrNo);
    }

    // 등록
    public void save(ProposalDto dto, MultipartFile[] files) throws BizException {
        Proposal proposal = modelMapper.map(dto, Proposal.class);

        List<ProposalImage> imageList = new ArrayList<>();
        proposal.setBeforeImages(imageList);
        for (MultipartFile file : files) {
            ProposalImage image = new ProposalImage();
            image.setProposal(proposal);
            imageList.add(image);
        }

        fileService.uploadImages(files, imageList, dto.getCreateId());

        repository.save(proposal);
    }

//    public void save(ProposalDto dto, MultipartFile[] beforeImageDtos) {
//        List<ProposalImageDto> imageDtos = new ArrayList<>();
//        ProposalImageDto imageDto = new ProposalImageDto();
//        imageDto.setServerFileNm("테스트");
//        imageDtos.add(imageDto);
//         dto.setBeforeImages(imageDtos);
//
//        Proposal proposal = modelMapper.map(dto, Proposal.class);
////        List<ProposalImage> beforeImages = imageDtos.stream().map(img -> modelMapper.map(img, ProposalImage.class)).collect(Collectors.toList());
////        proposal.setBeforeImages(beforeImages);
//
//        repository.save(proposal);
//    }

    public void updateById(Long mbrNo, Proposal member) {
//        Optional<Proposal> e = repository.findById(mbrNo);
//
//        if (e.isPresent()) {
//            e.get().setMbrNo(member.getMbrNo());
//            e.get().setId(member.getId());
//            e.get().setName(member.getName());
//            repository.save(member);
//        }
    }
}
