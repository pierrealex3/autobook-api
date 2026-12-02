package org.palemire.autobook.controller;

import lombok.RequiredArgsConstructor;
import org.palemire.autobook.api.PieceApi;
import org.palemire.autobook.dto.PieceCreatedDto;
import org.palemire.autobook.dto.PieceDefineAndBuyOperationDtoReq;
import org.palemire.autobook.mapper.PieceOperationMapper;
import org.palemire.autobook.service.PieceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PieceController implements PieceApi {

    private final PieceOperationMapper pieceOperationMapper;
    private final PieceService pieceService;

    /**
     * Creates a new piece through a buy operation for a specified vehicle.
     * This is the initial PieceOperation in the lifecycle of a Piece assigned to a vehicle.
     */
    @Override
    public ResponseEntity<PieceCreatedDto> createAndBuyPiece(Integer vehicleId, PieceDefineAndBuyOperationDtoReq pieceDefineAndBuyOperationDtoReq) {
        var pieceBuyOperationEntity = pieceOperationMapper.fromDtoToEntity(pieceDefineAndBuyOperationDtoReq);
        pieceService.createPieceBuyOperation(pieceBuyOperationEntity, vehicleId);

        return ResponseEntity.status(HttpStatus.CREATED).body(new PieceCreatedDto().xid(pieceBuyOperationEntity.getPiece().getXid()));
    }
}
