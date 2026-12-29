package com.blackanvil.ecommerce.color.service;

import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import com.blackanvil.ecommerce.color.dto.ColorCreateRequest;
import com.blackanvil.ecommerce.color.dto.ColorResponse;
import com.blackanvil.ecommerce.color.dto.ColorUpdateRequest;
import com.blackanvil.ecommerce.common.dto.StatusUpdateRequest;
import com.blackanvil.ecommerce.common.exception.AccessDeniedException;
import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.color.exception.ColorAlreadyExistsException;
import com.blackanvil.ecommerce.color.exception.ColorNotFoundException;
import com.blackanvil.ecommerce.color.mapper.ColorMapper;
import com.blackanvil.ecommerce.color.model.Color;
import com.blackanvil.ecommerce.color.repository.IColorRepository;
import com.blackanvil.ecommerce.user.model.UserRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ColorService {

    private final IColorRepository iColorRepository;
    private final ColorMapper colorMapper;

    /**
     * GET /colores                     : Por defecto devuelve solo los activos (vista pública / cliente).
     * GET /colores?includeInactive=true: Devuelve activos e inactivos (vista administrativa).
     * @param includeInactive solo incluir true si corresponde a un panel administrativo
     * @return listado con activos e inactivos o solo con activos dependiendo del includeInactive
     */
    @Transactional(readOnly = true)
    public List<ColorResponse> getColors(boolean includeInactive) {
        List<Color> colors = includeInactive
                ? iColorRepository.findAll()
                : iColorRepository.findAllByRowStatus(RowStatus.ACTIVE);

        return colors.stream().map(this.colorMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ColorResponse getColorById(Long id) {
        return this.colorMapper.toResponse(findColorByIdOrThrow(id));
    }

    @Transactional
    public ColorResponse createColor(ColorCreateRequest request) {
        String name = request.name().trim();
        String desc = request.desc().trim();
        String code = request.code().toUpperCase().trim();

        if (iColorRepository.existsByColorNameIgnoreCase(name))
            throw new ColorAlreadyExistsException("{ name: %s }".formatted(name));

        if (iColorRepository.existsByColorCodeIgnoreCase(code))
            throw new ColorAlreadyExistsException("{ code: %s }".formatted(code));

        Color color = Color.builder()
                .colorName(name)
                .colorDesc(desc)
                .colorCode(code)
                .build();

        Color savedColor = iColorRepository.save(color);

        log.info("Color creado exitosamente { ID: {}, nombre: {}, código: {} }", savedColor.getColorId(), savedColor.getColorName(), savedColor.getColorCode());

        return this.colorMapper.toResponse(savedColor);
    }

    @Transactional
    public ColorResponse updateColor(Long id, ColorUpdateRequest request) {
        Color color = findColorByIdOrThrow(id);

        String name = request.name().trim();
        String desc = request.desc().trim();
        String code = request.code().toUpperCase().trim();

        if (iColorRepository.existsByColorNameIgnoreCaseAndColorIdNot(name, id))
            throw new ColorAlreadyExistsException("{ name: %s }".formatted(name));

        if (iColorRepository.existsByColorCodeIgnoreCaseAndColorIdNot(code, id))
            throw new ColorAlreadyExistsException("{ code: %s }".formatted(code));

        color.setColorName(name);
        color.setColorDesc(desc);
        color.setColorCode(code);

        log.info("Color modificado exitosamente { ID: {}, nombre: {}, código: {} }", color.getColorId(), color.getColorName(), color.getColorCode());

        return this.colorMapper.toResponse(color);
    }

    @Transactional
    public ColorResponse updateColorStatus(
            Long id,
            StatusUpdateRequest request,
            AuthenticatedUserPrincipal actor
    ) {
        if (request.rowStatus() == RowStatus.DELETED && actor.role() != UserRole.ADMIN) {
            throw new AccessDeniedException("Solo un administrador puede eliminar registros de forma lógica.");
        }

        Color color = findColorByIdOrThrow(id);

        color.setRowStatus(request.rowStatus());

        log.info("Estado de Color modificado exitosamente { ID: {}, estado: {} }", color.getColorId(), color.getRowStatus());

        return this.colorMapper.toResponse(color);
    }

    public Color findColorByIdOrThrow(Long id) {
        return iColorRepository.findById(id)
                .orElseThrow(() -> new ColorNotFoundException("{ ID: %s }".formatted(id)));
    }

}